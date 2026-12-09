package org.example.shared.protocol.wialon;

public class WialonCrc16 {

    /**
     * CRC-16/ARC: reflected polynomial 0x8005, init 0, no final XOR.
     * Возвращает 16-битное значение.
     */
    public static int compute(byte[] data, int offset, int length) {
        int crc = 0x0000;
        for (int i = offset; i < offset + length; i++) {
            crc ^= (data[i] & 0xFF);
            for (int bit = 0; bit < 8; bit++) {
                if ((crc & 0x0001) != 0) {
                    crc = (crc >> 1) ^ 0xA001;
                } else {
                    crc >>>= 1;
                }
            }
        }

        return crc & 0xFFFF;
    }

    // Формат WialonIPS: 4 hex-символа upper-case, big-endian
    public static String toHexString(int crc) {
        return String.format("%04X", crc);
    }

    // Разобрать 4 hex-символа из пакета
    public static int parseHex(String hex) {
        return Integer.parseInt(hex, 16);
    }
}
