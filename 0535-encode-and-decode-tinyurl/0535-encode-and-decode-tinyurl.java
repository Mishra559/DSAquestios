import java.security.SecureRandom;

public class Codec {


    Map<String,String> map = new HashMap<>();

    // Encodes a URL to a shortened URL.
    public String encode(String longUrl) {

        String temp = generateShortCode();

        String shortCode = "http://tinyurl.com/" + temp;

        map.put(shortCode,longUrl);

        return shortCode;
    }

    // Decodes a shortened URL to its original URL.
    public String decode(String shortUrl) {

       return map.get(shortUrl);
        
    }


    private String generateShortCode(){
        String chars = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

        SecureRandom random = new SecureRandom();

         StringBuilder code = new StringBuilder();

        for (int i = 0; i < 6; i++) {
        int index = random.nextInt(chars.length());
        code.append(chars.charAt(index));
        }

        return code.toString();
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.decode(codec.encode(url));