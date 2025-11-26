import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

public class thread {
    public static void main(String[] args) {
        String a = "/a/b/c/abcdefg";
        String regex = "/a/b/c/?(?<segment>.*)";
        System.out.println(regex);
    }

}
