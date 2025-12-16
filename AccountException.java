class AccountException extends BusinessException {

    public AccountException(ErrorCode code, String message) {
        super(code, HttpStatus.BAD_REQUEST, message);
    }
}
