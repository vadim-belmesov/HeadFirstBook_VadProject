package ArrayTests;

import Arrays.Books;

public class BooksTestDrives {
  public static void main(String[] args) {
    //место в массиве под 3 объекта myBooks
    Books[] myBooks = new Books[3];
    int x = 0;

    myBooks[0] = new Books();
    myBooks[1] = new Books();
    myBooks[2] = new Books();

    myBooks[0].title = "Java";
    myBooks[1].title = "Java 5";
    myBooks[2].title = "Java 8";

    myBooks[0].author = "Bob";
    myBooks[1].author = "Sue";
    myBooks[2].author = "Jan";

    while (x < 3){
      System.out.print(myBooks[x].title);
      System.out.print(", author: ");
      System.out.print(myBooks[x++].author);
      //x++;
    }
  }
}
