package Arrays;

class Dog {
  String name;
  public static void main(String[] args) {
    Dog dog1 = new Dog();
    dog1.burk();
    dog1.name = "Bart";

    //Массив типа Dog
    Dog[] myDogs = new Dog[3];
    //и поместим в него несколько элементов
    myDogs[0] = new Dog();
    myDogs[1] = new Dog();
    myDogs[2] = dog1;

    //Теперь получаем доступ к объектам Dog
    // с помощью ссыпок из массива
    myDogs[0].name = "Fred";
    myDogs[1].name = "Jorg";

    //Кмммм... какое имя у myDogs [2]?
    System.out.println("Name of last Dog: ");
    System.out.println(myDogs[2].name);

    //Переберём все элементы массива
    //и вызовём для каждого метод bark()
    int x = 0;
    while (x < myDogs.length){
      myDogs[x].burk();
      x = x + 1;
    }
  }

  public void burk(){
    System.out.println(name + " says Gav Gav!");
  }
}
