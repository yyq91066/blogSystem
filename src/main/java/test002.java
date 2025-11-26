import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class test002 {

    private String httpGet(){
        RestTemplate restTemplate = new RestTemplate();
        String jsonString = restTemplate
                .getForObject("https://book.xueshenghui.top/api.php?act=chadan&oid=1914951", String.class);
        return jsonString;
    }
    
    public static void main(String[] args) {
        try {
            test002 tester = new test002();
            String jsonResponse = tester.httpGet();
            System.out.println("原始响应:");
            System.out.println(jsonResponse);
            
            // 将响应转换为JSON对象并格式化输出
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(jsonResponse);
            System.out.println("\n格式化JSON:");
            System.out.println(jsonNode.toPrettyString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}