package com.example.demo.Controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.demo.model.Review;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;  // ✅ Import this

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Controller to handle review submissions.
 */
@Controller
public class ReviewController {
    private static final Logger logger = LoggerFactory.getLogger(ReviewController.class);

//    @PostMapping("/review")
//    public String submitReview(
//            @RequestParam("productId") Long productId,
//            @RequestParam("productName") String productName,
//            @RequestParam("userName") String userName,
//            @RequestParam("reviewText") String reviewText,
//            RedirectAttributes redirectAttributes) {
//
//        logger.info("Received Review for Product ID: {}", productId);
//        logger.info("Product Name: {}", productName);
//        logger.info("User Name: {}", userName);
//        logger.info("Review Text: {}", reviewText);
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//        String currentDate = LocalDateTime.now().format(formatter);
//
//        Review review = new Review(productId, productName, userName, reviewText, currentDate);
////        model.addAttribute("review", review);
//        redirectAttributes.addFlashAttribute("review", review);
//
//        logger.info("Review added to model: {}", review);
//
//        return "redirect:/products/" + productId;
//    }
    @MessageMapping("/review")          // ✅ Handles messages sent to /shop/review
    @SendTo("/topic/reviews")           // ✅ Broadcasts to all subscribers of /topic/reviews
    public Review handleReview(Review review) {
    logger.info("Received review via WebSocket: {}", review);

    // Add current date and time
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    review.setDate(LocalDateTime.now().format(formatter));

    return review;  // ✅ Broadcasts the review to all clients
}
}