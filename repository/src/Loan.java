public class Loan {
    private static int totalLoans= 0;

    private int loanId;
    private String bookTitle;
    private int daysBorrowed;
    private double dailyFee;
    private boolean isReturned;

    public Loan(){
        this(0, "unknown", 1, 0.5, false);
        }

    public Loan(int loanId,String bookTitle,int daysBorrowed,double dailyFee,boolean isReturned) {
        this.loanId = loanId;
        this.bookTitle = bookTitle;
        this.daysBorrowed = daysBorrowed;
        this.dailyFee = dailyFee;
        this.isReturned = isReturned;
        totalLoans++;
    }
    //actions
    public void closeLoan(){
        isReturned = true;
    }
    public double calculateFee(){
        return daysBorrowed *dailyFee;
    }
    public void extendLoan(int extraDays){
        if(isReturned || extraDays <= 0){
            System.out.println("Cannot extend this loan");
            return;
        }
        daysBorrowed += extraDays;
    }
    public String loanReturned(){
        if(isReturned){
            return "loan is returned";
        }
         return "loan is not retuned";
    }
    //getters

    public static int getTotalLoans(){
        return totalLoans;
    }
    public int getLoanId() {
        return loanId;
    }
    public String getBookTitle() {
        return bookTitle;
    }
    public int getDaysBorrowed() {
        return daysBorrowed;
    }
    public double getDailyFee() {
        return dailyFee;
    }
    public boolean isReturned() {
        return isReturned;
    }

    //setters
    public void setLoanId(int loanId){
        if (loanId < 0){
            this.loanId = 0;
            return;
        }
        this.loanId = loanId;
    }
    public void setBookTitle(String bookTitle){
        if(bookTitle == null || bookTitle.isBlank()) {
            System.out.println("Book must have name");
            return;
        }
        this.bookTitle = bookTitle;
    }
    public void setDaysBorrowed(int daysBorrowed){
        if(daysBorrowed < 1){
            System.out.println("Days borrowed must be at least 1 day");
            return;
        }
        this.daysBorrowed = daysBorrowed;
    }
    public void setDailyFee(double dailyFee){
        if(dailyFee < 0){
            System.out.println("Daily fee cannot be less then zero");
            return;
        }
        this.dailyFee = dailyFee;
    }
    public void setReturned(boolean isReturned){
        this.isReturned = isReturned;
    }
}