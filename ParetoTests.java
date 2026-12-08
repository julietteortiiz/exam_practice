import org.junit.Test;
import org.junit.Assert;
import java.util.ArrayList;


public class ParetoTests{

    Pareto tester = new Pareto();

    @Test
    public void test1(){
        boolean[][] arr = {{true, true}, {true, false}};
        int[] result = {0};
        Assert.assertArrayEquals(tester.front(arr), result);
    }

    @Test
    public void test2(){
        boolean[][] arr = {{true, false, true}, {true, true, false}, {true, true, true}};
        int[] result = {2};
        Assert.assertArrayEquals(tester.front(arr), result);
    }
}