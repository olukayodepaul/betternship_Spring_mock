@RestController
@RequestMapping("/account")
class AccountController {

    @PostMapping
    public ResponseEntity<String> create(
            @Valid @RequestBody AccountInfo accountInfo) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(AccountService.createAccount(accountInfo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> get(@PathVariable int id) {
        return ResponseEntity.ok(AccountService.getAccount(id));
    }
}
