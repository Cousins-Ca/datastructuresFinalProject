package game.util;

import java.util.Map;
import java.util.HashMap;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.text.DecimalFormat;

  

    public class SaveManager {

        public enum Key {
            NONE,
            GREEN,
            SILVER,
            GOLD,
            DIAMOND;
        }

        public enum Attribute {
            NONE,
            PROVIRUS,
            ANTIVIRUS,
            ANTIPROVIRUS,
            OBSIDIAN,
            ALL;
        }

        private Map<String, Comparable> saveData;
        private Map<String, Integer> controlData;

        public SaveManager() {
            saveData = new HashMap<>();
            controlData = new HashMap<>();
            saveData = readSave(false);
            controlData = readControlSave(false);
        } // SaveManager

        public Map<String, Integer> getControls() {
            return controlData;
        } // getControls

        public Map<String, Comparable> getSave() {
            return saveData;
        } // getSave

        public void updateSave(float newTime, int numEnemies, int totalEnemies, int health, int levelNum, boolean godmode) {
            if (!godmode) {
                Key newKey = Key.GREEN;
                if (beatsSilverTime(newTime, levelNum)) {
                    newKey = Key.SILVER;
                }
                if (beatsGoldTime(newTime, levelNum)) {
                    if (numEnemies == 0) {
                        newKey = Key.DIAMOND;
                    } else {
                        newKey = Key.GOLD;
                    }
                }
                float newProTime = 999.999f;
                float newAntiTime = 999.999f;
                Attribute newAttribute = Attribute.NONE;
                if (numEnemies == totalEnemies) {
                    if (beatsObsidianTime(newTime, levelNum)) {
                        newAttribute = Attribute.OBSIDIAN;
                    } else {
                        newAttribute = Attribute.PROVIRUS;
                    }
                    newProTime = newTime;
                }
                if (numEnemies == 0) {
                    newAttribute = Attribute.ANTIVIRUS;
                    newAntiTime = newTime;
                }
                boolean newEfficient = (health == 4);
                DecimalFormat df = new DecimalFormat("##.###");
                float time = Float.parseFloat(saveData.get("level" + levelNum + "Time").toString());
                if (newTime < time) {
                    time = newTime;
                }
                float antiTime = Float.parseFloat(saveData.get("level" + levelNum + "AntiTime").toString());
                if (newAntiTime < antiTime) {
                    antiTime = newAntiTime;
                }
                float proTime = Float.parseFloat(saveData.get("level" + levelNum + "ProTime").toString());
                if (newProTime < proTime) {
                    proTime = newProTime;
                }
                String timeUpdate = df.format(time);
                String antiTimeUpdate = df.format(antiTime);
                String proTimeUpdate = df.format(proTime);
                Boolean efficient = Boolean.valueOf(saveData.get("level" + levelNum + "Efficient").toString());
                if (newEfficient) {
                    efficient = newEfficient;
                }
                String efficientUpdate = efficient.toString();
                Key key = Key.valueOf(saveData.get("level" + levelNum + "Key").toString());
                if (newKey.compareTo(key) > 0) {
                    key = newKey;
                }
                String keyUpdate = key.toString();
                Attribute attribute = Attribute.valueOf(saveData.get("level" + levelNum + "Attributes").toString());
                if ((attribute.equals(Attribute.PROVIRUS) && newAttribute.equals(Attribute.ANTIVIRUS))) {
                    attribute = Attribute.ANTIPROVIRUS;
                } else if (attribute.equals(Attribute.ANTIVIRUS) && newAttribute.equals(Attribute.PROVIRUS)) {
                    attribute = Attribute.ANTIPROVIRUS;
                } else if ((attribute.equals(Attribute.ANTIVIRUS) || attribute.equals(Attribute.ANTIPROVIRUS)) && newAttribute.equals(Attribute.OBSIDIAN)) {
                    attribute = Attribute.ALL;
                } else if (newAttribute.equals(Attribute.ANTIVIRUS) && attribute.equals(Attribute.OBSIDIAN)) {
                    attribute = Attribute.ALL;
                } else {
                    attribute = newAttribute;
                }
                String attributeUpdate = attribute.toString();
                String data = "";
                try (BufferedReader reader = new BufferedReader(new FileReader("save/save.sav"))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        data += line;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("save/save.sav"))) {
                    while (!data.equals("")) {
                        writer.write(data.substring(0, data.indexOf(':')));
                        if (data.substring(0, data.indexOf(':')).equals("level" + levelNum + "Time")) {
                            writer.write(":" + timeUpdate + ";");
                            writer.newLine();
                            data = data.substring(data.indexOf(';') + 1, data.length());
                            writer.write("level" + levelNum + "AntiTime:" + antiTimeUpdate + ";");
                            writer.newLine();
                            data = data.substring(data.indexOf(';') + 1, data.length());
                            writer.write("level" + levelNum + "ProTime:" + proTimeUpdate + ";");
                            writer.newLine();
                            data = data.substring(data.indexOf(';') + 1, data.length());
                            writer.write("level" + levelNum + "Key:" + keyUpdate + ";");
                            writer.newLine();
                            data = data.substring(data.indexOf(';') + 1, data.length());
                            writer.write("level" + levelNum + "Attributes:" + attributeUpdate + ";");
                            writer.newLine();
                            data = data.substring(data.indexOf(';') + 1, data.length());
                            writer.write("level" + levelNum + "Efficient:" + efficientUpdate + ";");
                        } else {
                            writer.write(data.substring(data.indexOf(':'), data.indexOf(';') + 1));
                        }
                        writer.newLine();
                        data = data.substring(data.indexOf(';') + 1, data.length());
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                saveData = readSave(false);
            }
        } // updateSave

        public void updateControls(String target, int newControl) {
            String data = "";
            try (BufferedReader reader = new BufferedReader(new FileReader("save/controls.sav"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    data += line;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("save/controls.sav"))) {
                while (!data.equals("")) {
                    writer.write(data.substring(0, data.indexOf(':')));
                    if (data.substring(0, data.indexOf(':')).equals(target)) {
                        writer.write(":" + newControl + ";");
                    } else {
                        writer.write(data.substring(data.indexOf(':'), data.indexOf(';') + 1));
                    }
                    writer.newLine();
                    data = data.substring(data.indexOf(';') + 1, data.length());
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } // updateControls

        public void resetControls() {
            File delete = new File("save/controls.sav");
            delete.delete();
            controlData = readControlSave(false);
        } // resetControls

        private Map<String, Comparable> readSave(boolean breakOff) {
            String data = "";
            try (BufferedReader reader = new BufferedReader(new FileReader("save/save.sav"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    data += line;
                }
            } catch (IOException e) {
                makeSaveFile();
                if (breakOff) {
                    e.printStackTrace();
                } else {
                    return readSave(true);
                }
            }
            int i = 0;
            while (!data.equals("")) {
                String mapString = data.substring(0, data.indexOf(':'));
                Comparable mapComparable;
                switch (i % 6) {
                    case 0 ->
                        mapComparable = Float.valueOf(data.substring(data.indexOf(':') + 1, data.indexOf(';')));
                    case 1 ->
                        mapComparable = Float.valueOf(data.substring(data.indexOf(':') + 1, data.indexOf(';')));
                    case 2 ->
                        mapComparable = Float.valueOf(data.substring(data.indexOf(':') + 1, data.indexOf(';')));
                    case 3 ->
                        mapComparable = Key.valueOf(data.substring(data.indexOf(':') + 1, data.indexOf(';')));
                    case 4 ->
                        mapComparable = Attribute.valueOf(data.substring(data.indexOf(':') + 1, data.indexOf(';')));
                    default ->
                        mapComparable = Boolean.valueOf(data.substring(data.indexOf(':') + 1, data.indexOf(';')));
                }
                data = data.substring(data.indexOf(';') + 1, data.length());
                saveData.put(mapString, mapComparable);
                i++;
            }
            return saveData;
        } // readSave

        private void makeSaveFile() {
            try {
                File save = new File("save/save.sav");
                save.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("save/save.sav"))) {
                for (int i = 1; i < 4; i++) {
                    writer.write("level" + i + "Time:999.99;");
                    writer.newLine();
                    writer.write("level" + i + "AntiTime:999.99;");
                    writer.newLine();
                    writer.write("level" + i + "ProTime:999.99;");
                    writer.newLine();
                    writer.write("level" + i + "Key:NONE;");
                    writer.newLine();
                    writer.write("level" + i + "Attributes:NONE;");
                    writer.newLine();
                    writer.write("level" + i + "Efficient:false;");
                    writer.newLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } // makeSaveFile

        private Map<String, Integer> readControlSave(boolean breakOff) {
            String data = "";
            try (BufferedReader reader = new BufferedReader(new FileReader("save/controls.sav"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    data += line;
                }
            } catch (IOException e) {
                makeControlSaveFile();
                if (breakOff) {
                    e.printStackTrace();
                } else {
                    return readControlSave(true);
                }
            }
    

    while (!data.equals("")) {
            String mapString = data.substring(0, data.indexOf(':'));
            int mapInt = Integer.parseInt(data.substring(data.indexOf(':') + 1, data.indexOf(';')));
            data = data.substring(data.indexOf(';') + 1, data.length());
            controlData.put(mapString, mapInt);
        }
        return controlData;
    } // readControlSave

    private void makeControlSaveFile() {
        try {
            File control = new File("save/controls.sav");
            control.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("save/controls.sav"))) {
            writer.write("left:263;");
            writer.newLine();
            writer.write("right:262;");
            writer.newLine();
            writer.write("up:265;");
            writer.newLine();
            writer.write("down:264;");
            writer.newLine();
            writer.write("jump:90;");
            writer.newLine();
            writer.write("flow:88;");
            writer.newLine();
            writer.write("attack:67;");
            writer.newLine();
            writer.write("pause:256;");
        } catch (IOException e) {
            e.printStackTrace();
        }
    } // makeControlSaveFile

    private boolean beatsSilverTime(float time, int levelNum) {
        boolean beats = false;
        switch (levelNum) {
            case 01 -> {
                beats = time < 30;
            }
            case 02 -> {
                beats = time < 30;
            }
            case 03 -> {
                beats = time < 30;
            }
        }
        return beats;
    } // beatsSilverTime

    private boolean beatsGoldTime(float time, int levelNum) {
        boolean beats = false;
        switch (levelNum) {
            case 1 -> {
                beats = time < 20;
            }
            case 2 -> {
                beats = time < 20;
            }
            case 3 -> {
                beats = time < 20;
            }
        }
        return beats;
    } // beatsGoldTime

    private boolean beatsObsidianTime(float time, int levelNum) {
        boolean beats = false;
        switch (levelNum) {
            case 1 -> {
                beats = time < 10;
            }
            case 2 -> {
                beats = time < 10;
            }
            case 3 -> {
                beats = time < 10;
            }
        }
        return beats;
    } // beatsObsidianTime

} // SaveManager
