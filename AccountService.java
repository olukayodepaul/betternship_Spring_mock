@Service
class AccountService {

    public static String createAccount(AccountInfo accountInfo) {
        return "successful: account created";
    }

    public static String getAccount(int userId) {
        if (userId <= 0) {
            throw new AccountException(
                ErrorCode.INVALID_INPUT,
                "User ID must be positive"
            );
        }
        return "successful: account details";
    }
}
