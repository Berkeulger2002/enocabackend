package com.example.course_platform.service;

import com.example.course_platform.entity.Cart;
import com.example.course_platform.entity.Course;
import com.example.course_platform.entity.Order;
import com.example.course_platform.entity.Student;
import com.example.course_platform.repository.CourseRepository;
import com.example.course_platform.repository.OrderRepository;
import com.example.course_platform.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService; // Sepeti boşaltmak için kullanacağız
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    // PlaceOrder: Sepeti onaylar, kursları öğrenciye atar, kontenjanı düşer ve sipariş kodu üretir.
    // @Transactional anotasyonu, bu uzun işlemin ortasında bir hata çıkarsa her şeyi geri almayı (rollback) sağlar.
    @Transactional
    public Order placeOrder(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Öğrenci bulunamadı!"));

        Cart cart = student.getCart();

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Sepetiniz boş, sipariş verilemez!");
        }

        // 1. Yeni sipariş (fatura) kaydını oluştur
        Order order = new Order();
        order.setStudent(student);
        order.setTotalPrice(cart.getTotalPrice());

        // ORD- ile başlayan rastgele 8 haneli benzersiz bir sipariş kodu üret
        order.setOrderCode("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());

        // 2. Sepetteki her bir kurs için işlemleri yap
        cart.getItems().forEach(cartItem -> {
            Course course = cartItem.getCourse();

            // Öğrencinin sahip olduğu kurslar listesine bu kursu ekle
            student.getEnrolledCourses().add(course);

            // Kursun mevcut öğrenci sayısını 1 artır
            course.setCurrentEnrolled(course.getCurrentEnrolled() + 1);

            // Kontenjan tamamen dolduysa, kursu artık satın alınamaz yap
            if (course.getCurrentEnrolled() >= course.getMaxCapacity()) {
                course.setPurchasable(false);
            }

            courseRepository.save(course);
        });

        // 3. Öğrenciyi güncel kurslarıyla birlikte kaydet
        studentRepository.save(student);

        // 4. Sipariş tamamlandığı için sepeti tamamen boşalt
        cartService.emptyCart(studentId);

        // 5. Siparişi veritabanına kaydet ve döndür
        return orderRepository.save(order);
    }

    // GetOrderForCode: Sipariş koduna göre arama yapar
    public Order getOrderForCode(String orderCode) {
        Order order = orderRepository.findByOrderCode(orderCode);
        if (order == null) {
            throw new RuntimeException("Bu koda ait bir sipariş bulunamadı!");
        }
        return order;
    }

    // GetAllOrdersForCustomer: Öğrencinin geçmiş tüm siparişlerini listeler
    public List<Order> getAllOrdersForCustomer(Long studentId) {
        return orderRepository.findAllByStudentId(studentId);
    }
}