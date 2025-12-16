@RestController
@RequestMapping("/order")
class OrderController {

    @PutMapping
    public String createOrder(
            @RequestParam String userId,
            @RequestParam double amount) {

        return PaymentService.payment(userId, amount);
    }
}
