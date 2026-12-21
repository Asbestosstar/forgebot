package nl.finnt730.paste;

public final class CAPaste extends MCLogs {
    @Override
    public String getResultURL(String content) throws java.io.IOException {
        String sup = super.getResultURL(content);
        if (sup == null) return null;
        return sup.replace("mclo.gs/", "p.kdan.dev/");
    }

    @Override
    public String getId() {
        return "capaste";
    }
}
