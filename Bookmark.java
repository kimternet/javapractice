import java.util.*;

public class Bookmark {

    // 1) 필드 (데이터가 들어갈 칸)
    public int id;
    public String title;
    public String url;
    public List<String> tags;

    // 2) 생성자(필드를 채우는 방법을 정의)

    public Bookmark(int id, String title, String url, List<String> tags) {
        this.id = id;
        this.title = title;
        this.url = url;
        
        // 외부 리스트
        this.tags = new ArrayList<>(tags);
    }

    // 3) 사람이 읽기 쉬운 출력 형식
    @Override
    public String toString() {
        String tagStr = String.join("|", tags);
        return "#" + id + " " + title + " (" + url + ") [" + tagStr + "]";
    }


}
