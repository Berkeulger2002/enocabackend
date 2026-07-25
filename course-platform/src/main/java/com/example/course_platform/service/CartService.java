package com.example.course_platform.service;

import com.example.course_platform.entity.Cart;
import com.example.course_platform.entity.CartItem;
import com.example.course_platform.entity.Course;
import com.example.course_platform.entity.Student;
import com.example.course_platform.repository.CartItemRepository;
import com.example.course_platform.repository.CartRepository;
import com.example.course_platform.repository.CourseRepository;
import com.example.course_platform.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final CartItemRepository cartItemRepository;

    // GetCart
    public Cart getCart(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Öğrenci bulunamadı!"));
        return student.getCart();
    }

    // AddCourseToCart
    public Cart addCourseToCart(Long studentId, Long courseId) {
        Cart cart = getCart(studentId);
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Kurs bulunamadı!"));

        // 1. KONTROL: Kurs satın alınabilir durumda mı? (Kontenjan dolmuş olabilir)
        if (!course.isPurchasable() || course.getCurrentEnrolled() >= course.getMaxCapacity()) {
            throw new RuntimeException("Bu kursun kontenjanı dolmuştur veya şu an satışa kapalıdır!");
        }

        // 2. KONTROL: Öğrenci bu kursu zaten satın almış mı?
        boolean alreadyOwned = cart.getStudent().getEnrolledCourses().stream()
                .anyMatch(c -> c.getId().equals(courseId));
        if (alreadyOwned) {
            throw new RuntimeException("Bu kursu zaten satın aldınız!");
        }

        // 3. KONTROL: Kurs zaten anlık olarak sepette var mı?
        boolean alreadyInCart = cart.getItems().stream()
                .anyMatch(item -> item.getCourse().getId().equals(courseId));
        if (alreadyInCart) {
            throw new RuntimeException("Bu kurs zaten sepetinizde bulunuyor!");
        }

        // Kural İsteri: Sepete ekleme işlemi ve Fiyatın farklı tabloda (CartItem) tutulması
        CartItem cartItem = new CartItem();
        cartItem.setCart(cart);
        cartItem.setCourse(course);
        cartItem.setPriceAtAddition(course.getPrice()); // Eklenen anki fiyatı sabitliyoruz

        cart.getItems().add(cartItem);

        // Fiyatı yeniden hesapla ve sepete kaydet
        recalculateCartTotal(cart);

        return cartRepository.save(cart);
    }

    // RemoveCourseFromCart
    public Cart removeCourseFromCart(Long studentId, Long cartItemId) {
        Cart cart = getCart(studentId);

        CartItem itemToRemove = cart.getItems().stream()
                .filter(item -> item.getId().equals(cartItemId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Sepette böyle bir ürün bulunamadı!"));

        cart.getItems().remove(itemToRemove);
        cartItemRepository.delete(itemToRemove); // Veritabanından (ara tablodan) siliyoruz

        // Fiyatı yeniden hesapla ve sepete kaydet
        recalculateCartTotal(cart);

        return cartRepository.save(cart);
    }

    // EmptyCart
    public Cart emptyCart(Long studentId) {
        Cart cart = getCart(studentId);
        cart.getItems().clear(); // Tüm öğeleri temizle
        cart.setTotalPrice(BigDecimal.ZERO); // Sepet fiyatını sıfırla
        return cartRepository.save(cart);
    }

    // Sepet toplamını hesaplayan yardımcı metod (UpdateCart mantığını da barındırır)
    private void recalculateCartTotal(Cart cart) {
        BigDecimal total = cart.getItems().stream()
                .map(CartItem::getPriceAtAddition)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotalPrice(total);
    }
}