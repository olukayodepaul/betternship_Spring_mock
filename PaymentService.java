@Service
class PaymentService {

    public static String payment(String userId, double amount) {

        if (amount <= 0) {
            throw new PaymentException(
                ErrorCode.INVALID_AMOUNT,
                "Payment amount must be greater than zero"
            );
        }

        if (amount > Wallet.balance()) {
            throw new PaymentException(
                ErrorCode.INSUFFICIENT_FUNDS,
                "Insufficient wallet balance"
            );
        }

        return "successful: payment completed";
    }
}
