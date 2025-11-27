package valid.uph.payment.helper;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class HashHelper {

    private HashHelper() {
        // Private constructor to prevent instantiation
    }

    /**
     * Generates SHA1 hash in the same way as PHP's sha1($totalamount.$mall_id.$sharedkey.$order_number.$status.$verifystatus)
     *
     * @param totalAmount  The total amount of the transaction
     * @param mallId       The mall/merchant ID
     * @param sharedKey    The shared secret key
     * @param orderNumber  The order number
     * @param status       The transaction status
     * @param verifyStatus The verification status
     * @return SHA1 hash as hex string
     * @throws RuntimeException if SHA1 algorithm is not available
     */
    public static String generatePaymentHash(String totalAmount, String mallId,
                                             String sharedKey, String orderNumber,
                                             String status, String verifyStatus) {
        try {
            // Concatenate all parameters in the exact same order as PHP
            String input = totalAmount + mallId + sharedKey + orderNumber + status + verifyStatus;

            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] hashBytes = md.digest(input.getBytes(StandardCharsets.UTF_8));

            return bytesToHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-1 algorithm not available", e);
        }
    }

    /**
     * Converts byte array to hex string
     */
    private static String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }
}