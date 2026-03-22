public class Main {
    public static void main(String[] args){
        Hero hero = new Hero();
        CanSwim swimmer = hero;
        swimmer.swim();
        CanFight fighter = hero;
        fighter.fight();
    }
}
