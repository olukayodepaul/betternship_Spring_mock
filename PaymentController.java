@RestController
@RequestMapping("/payment")
class PaymentController {

    @PutMapping
    public String makePayment(
            @RequestParam String userId,
            @RequestParam double amount) {

        return PaymentService.payment(userId, amount);
    }
}
