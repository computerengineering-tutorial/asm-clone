package jdk28;

import java.io.FileOutputStream;
import java.io.IOException;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;

/**
 * Generates classes with loadable descriptors.
 * TODO: generate them instead with javac, from a Java source file.
 *
 * @author Eric Bruneton
 */
public class DumpAllStructures implements Opcodes {

  public static void main(final String[] args) throws IOException {
    FileOutputStream fileOutputStream = new FileOutputStream("AllStructures.class");
    fileOutputStream.write(dump("jdk28/AllStructures"));
    fileOutputStream.close();
  }

  public static byte[] dump(String className) {
    ClassWriter classWriter = new ClassWriter(0);
    classWriter.visit(V28, ACC_PUBLIC, className, null, "java/lang/Object", null);

    classWriter.visitLoadableDescriptor("I");
    classWriter.visitLoadableDescriptor("Ljava/util/Optional;");
    classWriter.visitLoadableDescriptor("[J");
    classWriter.visitLoadableDescriptor("[[Ljava/util/Optional;");

    classWriter.visitEnd();
    return classWriter.toByteArray();
  }
}
