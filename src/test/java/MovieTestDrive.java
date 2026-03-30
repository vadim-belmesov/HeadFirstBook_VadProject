public class MovieTestDrive {
  public static void main(String[] args) {

    Druft printer = new Druft();
    printer.printer();

    System.setProperty("file.encoding", "Windows-1252");
    Movie one = new Movie();
      one.title = "Как прогореть на акциях";
      one.genre = "Трагедия";
      one.rating = -2;
    Movie two = new Movie();
      two.title = "Потерянные в офисе";
      two.genre = "Комедия";
      two.rating = 5;
      two.playIt();
    Movie three = new Movie();
      three.title = "Байт-клуб";
      three.genre = "Трагедия, но в целом весёлая";
      three.rating = 127;
  }
}
