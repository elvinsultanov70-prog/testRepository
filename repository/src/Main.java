import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("---------Books------------");
        Book defaultBook = new Book();
        Book book1 = new Book("The Hobbit","J.R.R Tolkien",1927,12.0,true);
        Book book2 = new Book("1984", "George Orwell", 1949,9.99,false);

        System.out.println(defaultBook.getBookDescription());
        System.out.println(book1.getBookDescription());
        System.out.println(book2.getBookDescription());

        System.out.println("---------Members-------------");
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Enter member ID: ");
        int ID = scanner.nextInt();
        Member guest = new Member();
        Member member = new Member(name,ID,0,true);
        System.out.println("Member: "+ member.getName() + " (ID-" + member.getMemberId() + ")");
        System.out.println("Guest: "+ guest.getName() + " (ID-" + guest.getMemberId() + ")");

        Loan loan  = new Loan(1,book1.getTitle(),7, 0.5,false);
        Loan emptyLoan = new Loan();
        System.out.println("---------Editing info-----------");
        System.out.println("Before: " + book2.getBookDescription());
        book2.setPrice(15.0);
        book2.setYear(1900);
        book2.setYear(2077);
        book2.setPrice(-10);
        System.out.println("After: " + book2.getBookDescription());
        System.out.println("Member active before: " + member.getIsActive());
        member.setIsActive(false);
        System.out.println("Member active after: "+ member.getIsActive() + "  Can Borrow? " + member.canBorrow());
        member.setIsActive(true);
        System.out.println("-----------Book dnd member interaction-------------");
        System.out.println("Age of " + book1.getTitle()+ " is " + book1.getAgeOfBook(2026)+ " years");
        if (member.canBorrow() && book1.borrow()){
            member.takeBook();
            System.out.println(member.getName() + " borrowed " + book1.getBookDescription());
        }
        System.out.println("Book now: " + book1.getBookDescription());
        System.out.println("Member borrowed count: " + member.getBorrowedBooks());
        System.out.println("----------Loan--------------");
        System.out.println("Loan fee(" + loan.getDaysBorrowed() + ") is $" + loan.calculateFee());
        loan.extendLoan(4);
        System.out.println("After extension("+ loan.getDaysBorrowed()+ ") is $" + loan.calculateFee());
        loan.closeLoan();
        loan.extendLoan(3);
        book1.giveBack();
        member.returnBook();
        System.out.println("Returned: " + loan.loanReturned()+ ", " + book1.getTitle());
        System.out.println("-----------Array------------");
        Book [] books = {book1,book2,defaultBook};
        double total = 0;
        for (Book b : books) {
            System.out.println('-' + b.getBookDescription() +" $"+ b.getPrice());
            total += b.getPrice();
        }
        System.out.println("Total value of collection is $"+ total);
        System.out.println("---------Statistics--------");
        System.out.println("Total books created " + Book.getTotalBooks());
        System.out.println("Total member created " + Member.getMemberCount());
        System.out.println("Total loans created " + Loan.getTotalLoans());
    }
}