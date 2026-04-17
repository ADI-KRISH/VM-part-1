package VM;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class VMtranslator {

    public static final String INPUT_FILE_PATH = "vmcode.txt";
    public static final String OUTPUT_FILE_PATH = "output.txt";

    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader(INPUT_FILE_PATH));
             BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE_PATH))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().startsWith("//")) {
                    continue;
                }
                if (line.trim().startsWith("Push")) {
                    writer.write(line);
                    writer.newLine();
                    processPush(line, writer);
                    writer.newLine();
                } else if (line.trim().startsWith("Pop")) {
                    writer.write(line);
                    writer.newLine();
                    processPop(line, writer);
                    writer.newLine();
                } else if (line.trim().startsWith("add")) {
                    writer.write(line);
                    writer.newLine();
                    writer.write(Code_Generator.add());
                    writer.newLine();
                } else if (line.trim().startsWith("sub")) {
                    writer.write(line);
                    writer.newLine();
                    writer.write(Code_Generator.sub());
                    writer.newLine();
                } else if (line.trim().startsWith("neg")) {
                    writer.write(line);
                    writer.newLine();
                    writer.write(Code_Generator.neg());
                    writer.newLine();
                } else if (line.trim().startsWith("eq")) {
                    writer.write(line);
                    writer.newLine();
                    writer.write(Code_Generator.eq());
                    writer.newLine();
                } else if (line.trim().startsWith("not")) {
                    writer.write(line);
                    writer.newLine();
                    writer.write(Code_Generator.not());
                    writer.newLine();
                } else if (line.trim().startsWith("or")) {
                    writer.write(line);
                    writer.newLine();
                    writer.write(Code_Generator.or());
                    writer.newLine();
                } else if (line.trim().startsWith("and")) {
                    writer.write(line);
                    writer.newLine();
                    writer.write(Code_Generator.and());
                    writer.newLine();
                } else if (line.startsWith("lt")) {
                    writer.write(line);
                    writer.newLine();
                    writer.write(Code_Generator.lt());
                    writer.newLine();
                } else if (line.startsWith("gt")) {
                    writer.write(line);
                    writer.newLine();
                    writer.write(Code_Generator.gt());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void processPush(String line, BufferedWriter writer) throws IOException {
        List<String> parts = Code_Generator.convertStringToList(line);
        String segment = parts.get(1);
        String index = parts.get(2);

        if (segment.equals("Constant")) {
            writer.write(Code_Generator.constant(index));
        } else if (segment.equals("Argument")) {
            writer.write(Code_Generator.Argument(index));

        } else if (segment.equals("Local")) {
            writer.write(Code_Generator.local(index));

        } else if (segment.equals("This")) {
            writer.write(Code_Generator.This(index));

        } else if (segment.equals("That")) {
            writer.write(Code_Generator.That(index));

        } else if (segment.equals("Temp")) {
            writer.write(Code_Generator.temp(index));

        } else if (segment.equals("Static")) {
            writer.write(Code_Generator.Static(index));

        } else if (segment.equals("Pointer")) {
            writer.write(Code_Generator.pointer(index));

        }
    }

    private static void processPop(String line, BufferedWriter writer) throws IOException {
        List<String> partsPop = Code_Generator.convertStringToList(line);
        String SegmentPop = partsPop.get(1);
        String indexPop = partsPop.get(2);

        if (SegmentPop.equals("Constant")) {
            writer.write(Code_Generator.constant(indexPop));

        } else if (SegmentPop.equals("Argument")) {
            writer.write(Code_Generator.popArgument(indexPop));

        } else if (SegmentPop.equals("Local")) {
            writer.write(Code_Generator.popLocal(indexPop));

        } else if (SegmentPop.equals("This")) {
            writer.write(Code_Generator.popThis(indexPop));

        } else if (SegmentPop.equals("That")) {
            writer.write(Code_Generator.popThat(indexPop));

        } else if (SegmentPop.equals("Temp")) {
            writer.write(Code_Generator.popTemp(indexPop));

        } else if (SegmentPop.equals("Static")) {
            writer.write(Code_Generator.popStatic(indexPop));

        } else if (SegmentPop.equals("Pointer")) {
            writer.write(Code_Generator.popPointer(indexPop));
            writer.newLine();
        }
    }
}
