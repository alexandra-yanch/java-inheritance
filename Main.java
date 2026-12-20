public class Main {
  public static void main(String[] args) {
    Penguin p = new Penguin("Пингвин Женя", 3, 34.6, false, "Антарктида", 500.0,
                            35.5, 70.8, "Императорский", 110.3, "Чёрно-белое");

    p.move();
    p.eat();
    p.sleep();
    p.drift();
    p.fly();
    p.swim();
    p.slideOnBelly();
    p.incubateEgg();
    p.climbOnIce();
  }
}