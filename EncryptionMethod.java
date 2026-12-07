import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class EncryptionMethod 
{
    private SecretKeySpec secretKey;   //  AES key made from the password


    public EncryptionMethod(String password) 
    {
        String sixteen = (password + "0000000000000000").substring(0, 16);
        secretKey = new SecretKeySpec(sixteen.getBytes(), "AES");
    }

    // Scramble with AES, then turn the scrambled result into readable text with Base64.
    public String encrypt(String message) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            return Base64.getEncoder().encodeToString(cipher.doFinal(message.getBytes()));
        } 
        catch (Exception e) 
        {
            return "ENCRYPTION ERROR";
        }
    }

    // Do the same steps backwards: Base64 decode, then AES decrypt.
    public String decrypt(String encrypted)
     {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            return new String(cipher.doFinal(Base64.getDecoder().decode(encrypted)));
        } 
        catch (Exception e)
        {
            return "DECRYPTION ERROR";
        }
    }
}