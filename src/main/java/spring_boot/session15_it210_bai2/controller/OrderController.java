package spring_boot.session15_it210_bai2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import spring_boot.session15_it210_bai2.repository.OrderRepository;
import spring_boot.session15_it210_bai2.service.impl.OrderServiceImpl;

@Controller
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderServiceImpl orderService;

    @GetMapping("/cancel/{id}")
    public String cancel(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        String message = orderService.handleCancelOrder(id);
        redirectAttributes.addFlashAttribute("message", message);
        return "redirect:/orders/list";
    }
    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/list")
    public String list(org.springframework.ui.Model model) {
        model.addAttribute("orders", orderRepository.findAll());
        return "order-list";
    }
}