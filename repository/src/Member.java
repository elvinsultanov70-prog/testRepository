public class Member {
    private static int memberCount = 0;

    private String name;
    private int memberId;
    private int borrowedBooks;
    private boolean isActive;

    public Member(){
        this("Unknown", 0, 0, true);
    }
    public Member(String name, int memberId, int borrowedBooks, boolean isActive){
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks = borrowedBooks;
        this.isActive = isActive;
        memberCount++;
    }
    //actions
    public boolean canBorrow(){
        return isActive;
    }
    public boolean takeBook(){
        if(!canBorrow()){
            return false;
        }
        borrowedBooks++;
        return true;
    }
    public void returnBook(){
        if (borrowedBooks > 0){
            borrowedBooks--;
        }
    }
    //setters

    public void setName(String name){
        this.name = name;
        if(name == null || name.isBlank()) {
            System.out.println("Name cannot be empty");
            return;
        }
        this.name=name;
    }
    public void setMemberId(int memberId){
        if (memberId < 0){
            this.memberId = 0;
            return;
        }
        this.memberId = memberId;
    }
    public void setBorrowedBooks(int borrowedBooks){
        this.borrowedBooks = borrowedBooks;
    }
    public void setIsActive(boolean isActive){
        this.isActive = isActive;
    }
    //getters

    public String getName(){
        return name;
    }
    public int getMemberId(){
        return memberId;
    }
    public int getBorrowedBooks(){
        return borrowedBooks;
    }
    public boolean getIsActive(){
        return isActive;
    }
    public static int getMemberCount(){
        return memberCount;
    }
}
