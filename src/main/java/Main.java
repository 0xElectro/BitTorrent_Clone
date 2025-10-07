import com.google.gson.Gson;
import com.dampcake.bencode.Type;
import com.dampcake.bencode.Bencode;

public class Main {
  private static final Gson gson = new Gson();

  public static void main(String[] args) throws Exception {
    // You can use print statements as follows for debugging, they'll be visible
    // when running tests.
    System.err.println("Logs from your program will appear here!");
    String command = args[0];
    if ("decode".equals(command)) {

      String bencodedValue = args[1];
      Object decoded;
      try {
        decoded = decodeBencode(bencodedValue);
      } catch (RuntimeException e) {
        System.out.println(e.getMessage());
        return;
      }
      System.out.println(gson.toJson(decoded));

    } else {
      System.out.println("Unknown command: " + command);
    }

  }

  static Object decodeBencode(String bencodedString) {
    Bencode bencode = new Bencode();
    if (Character.isDigit(bencodedString.charAt(0))) {
      return bencode.decode(bencodedString.getBytes(), Type.STRING);
    } else if (bencodedString.charAt(0) == 'i') {
      return bencode.decode(bencodedString.getBytes(), Type.NUMBER);
    } else if (bencodedString.charAt(0) == 'l') {
      return bencode.decode(bencodedString.getBytes(), Type.LIST);
    } else if (bencodedString.charAt(0) == 'd') {
      return bencode.decode(bencodedString.getBytes(), Type.DICTIONARY);
    } else {
      throw new RuntimeException("Only strings are supported at the moment");
    }
  }

}
