public class MemberNotFoundException extends Exception {
    public MemberNotFoundException(int memberId) {
        super("Member with ID " + memberId + " was not found.");
    }
}
