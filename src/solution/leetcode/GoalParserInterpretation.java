package solution.leetcode;

public class GoalParserInterpretation {
    public static void main(String[] args) {
        GoalParserInterpretation gpe = new GoalParserInterpretation();
        System.out.println(gpe.interpret("G()(al)"));
        System.out.println(gpe.interpret("G()()()()(al)"));
        System.out.println(gpe.interpret("(al)G(al)()()G"));
    }
    public String interpret(String command) {
        return command.replace("()","o").replace("(","").replace(")","");
    }
}
