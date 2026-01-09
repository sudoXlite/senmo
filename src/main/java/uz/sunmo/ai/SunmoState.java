package uz.sunmo.ai;

/**
 * SUNMO Mob States
 * Aqlli AI uchun holatlar
 *
 * STALK   - Playerni kuzatadi, hujum qilmaydi
 * HUNT    - Player kuchini sinab ko‘radi, zaif bo‘lsa hujum qiladi
 * DESTROY - Player uyini buzadi, tuzoq qo‘yadi
 * EXECUTE - Player o‘ldirilmaguncha hujum qiladi
 */
public enum SunmoState {
    STALK,
    HUNT,
    DESTROY,
    EXECUTE;

    /**
     * Keyingi state transition
     * O‘yin logikasiga qarab state’ni oshirish
     */
    public SunmoState next() {
        switch (this) {
            case STALK: return HUNT;
            case HUNT: return DESTROY;
            case DESTROY: return EXECUTE;
            case EXECUTE: return EXECUTE; // oxirgi state, davom etadi
            default: return STALK;
        }
    }
}