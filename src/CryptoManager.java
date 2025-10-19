/**
 * This is a utility class that encrypts and decrypts a phrase using two
 * different approaches. The first approach is called the Caesar Cipher and is a
 * simple substitution cipher where characters in a message are replaced by a
 * substitute character. The second approach, due to Giovan Battista Bellaso,
 * uses a key word, where each character in the word specifies the offset for
 * the corresponding character in the message, with the key word wrapping around
 * as needed.
 * * @author Yousif Aluobaidy
 * @version 10/16/2025
 */
// git in eclipse is hard 
public class CryptoManager {
	
	private static final char LOWER_RANGE = ' ';
	private static final char UPPER_RANGE = '_';
	private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;

	/**
	 * This method determines if a string is within the allowable bounds of ASCII codes 
	 * [cite_start]according to the LOWER_RANGE and UPPER_RANGE characters[cite: 29].
	 * @param plainText a string to be encrypted, if it is within the allowable bounds
	 * [cite_start]@return true if all characters are within the allowable bounds, false if any character is outside [cite: 31]
	 */
	public static boolean isStringInBounds (String plainText) {
		for (int i = 0; i < plainText.length(); i++) {
			char ch = plainText.charAt(i);
			if (ch < LOWER_RANGE || ch > UPPER_RANGE) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Encrypts a string according to the Caesar Cipher.  The integer key specifies an offset
	 * [cite_start]and each character in plainText is replaced by the character "offset" away from it[cite: 35].
	 * [cite_start]@param plainText an uppercase string to be encrypted. [cite: 34]
	 * [cite_start]@param key an integer that specifies the offset of each character [cite: 35]
	 * [cite_start]@return the encrypted string [cite: 36]
	 */
	public static String caesarEncryption(String plainText, int key) {
		if (!isStringInBounds(plainText)) {
			return "The selected string is not in bounds, Try again."; 
		}
		
		StringBuilder encryptedText = new StringBuilder();
		
		for (int i = 0; i < plainText.length(); i++) {
			char plainChar = plainText.charAt(i);
			int encryptedCharAscii = (int)plainChar + key;
			
			while (encryptedCharAscii > UPPER_RANGE) {
				encryptedCharAscii -= RANGE;
			}
			
			encryptedText.append((char)encryptedCharAscii);
		}
		
		return encryptedText.toString();
	}
	
	/**
	 * Encrypts a string according the Bellaso Cipher.  Each character in plainText is offset 
	 * according to the ASCII value of the corresponding character in bellasoStr, which is repeated
	 * [cite_start]to correspond to the length of plainText[cite: 47, 81].
	 * @param plainText an uppercase string to be encrypted.
	 * @param bellasoStr an uppercase string that specifies the offsets, character by character.
	 * [cite_start]@return the encrypted string [cite: 48]
	 */
	public static String bellasoEncryption (String plainText, String bellasoStr) {
		if (!isStringInBounds(plainText)) {
			return "The selected string is not in bounds, Try again.";
		}

		StringBuilder encryptedText = new StringBuilder();
		int keyLength = bellasoStr.length();
		
		for (int i = 0; i < plainText.length(); i++) {
			char plainChar = plainText.charAt(i);
			char keyChar = bellasoStr.charAt(i % keyLength); 
			int encryptedCharAscii = (int)plainChar + (int)keyChar;
			

			while (encryptedCharAscii > UPPER_RANGE) {
				encryptedCharAscii -= RANGE;
			}
			
			encryptedText.append((char)encryptedCharAscii);
		}
		
		return encryptedText.toString();
	}
	
	/**
	 * Decrypts a string according to the Caesar Cipher.  The integer key specifies an offset
	 * [cite_start]and each character in encryptedText is replaced by the character "offset" characters before it. [cite: 43]
	 * [cite_start]This is the inverse of the encryptCaesar method. [cite: 41]
	 * [cite_start]@param encryptedText an encrypted string to be decrypted. [cite: 42]
	 * [cite_start]@param key an integer that specifies the offset of each character [cite: 42]
	 * [cite_start]@return the plain text string [cite: 44]
	 */
	public static String caesarDecryption (String encryptedText, int key) {
		StringBuilder decryptedText = new StringBuilder();
		
		for (int i = 0; i < encryptedText.length(); i++) {
			char encryptedChar = encryptedText.charAt(i);
			int decryptedCharAscii = (int)encryptedChar - key;
			
			// Wrap the character around if it falls below the lower range
			while (decryptedCharAscii < LOWER_RANGE) {
				decryptedCharAscii += RANGE;
			}
			
			decryptedText.append((char)decryptedCharAscii);
		}
		
		return decryptedText.toString();
	}
	
	/**
	 * Decrypts a string according the Bellaso Cipher.  Each character in encryptedText is replaced by
	 * the character corresponding to the character in bellasoStr, which is repeated
	 * [cite_start]to correspond to the length of plainText. [cite: 51] [cite_start]This is the inverse of the encryptBellaso method. [cite: 52]
	 * [cite_start]@param encryptedText an uppercase string to be encrypted. [cite: 53]
	 * [cite_start]@param bellasoStr an uppercase string that specifies the offsets, character by character. [cite: 54]
	 * [cite_start]@return the decrypted string [cite: 55]
	 */
	public static String bellasoDecryption(String encryptedText, String bellasoStr) {
		StringBuilder decryptedText = new StringBuilder();
		int keyLength = bellasoStr.length();
		
		for (int i = 0; i < encryptedText.length(); i++) {
			char encryptedChar = encryptedText.charAt(i);
			char keyChar = bellasoStr.charAt(i % keyLength);
			
			int decryptedCharAscii = (int)encryptedChar - (int)keyChar;
			
			// Wrap the character around if it falls below the lower range
			while (decryptedCharAscii < LOWER_RANGE) {
				decryptedCharAscii += RANGE;
			}
			
			decryptedText.append((char)decryptedCharAscii);
		}
		
		return decryptedText.toString();
	}
}