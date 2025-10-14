public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Test one: ");
        WordMatch w = new WordMatch("mississippi");
        System.out.println(w.scoreGuess("i"));
        System.out.println(w.scoreGuess("iss"));
        System.out.println(w.scoreGuess("issipp"));
        System.out.println(w.scoreGuess("mississippi"));

        System.out.println("\ntest two: ");
        WordMatch game1 = new WordMatch("aaaabb");
        System.out.println(game1.scoreGuess("a"));
        System.out.println(game1.scoreGuess("aa"));
        System.out.println(game1.scoreGuess("aaa"));
        System.out.println(game1.scoreGuess("aabb"));
        System.out.println(game1.scoreGuess("c"));

        System.out.println("\nTest three: ");
        WordMatch game2 = new WordMatch("concatenation");
        System.out.println(game2.scoreGuess("ten"));
        System.out.println(game2.scoreGuess("nation"));
        System.out.println(game2.findBetterGuess("ten", "nation"));
        System.out.println(game2.scoreGuess("con"));
        System.out.println(game2.scoreGuess("cat"));
        System.out.println(game2.findBetterGuess("cat", "con"));
    }
}