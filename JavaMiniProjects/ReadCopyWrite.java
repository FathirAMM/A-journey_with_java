/*
 Mini project 2: read a file, keep its content in a variable,
 then write that content to another file.
 Only uses byte stream classes: FileInputStream and FileOutputStream.

 Run:  java ReadCopyWrite input.txt output.txt
 (with no arguments it uses input.txt and output.txt in the current folder)
 */

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReadCopyWrite {

	public static void main(String[] args) {
		// The first version had paths fixed to one Windows desktop, so it only ran on that PC.
		String source = args.length > 0 ? args[0] : "input.txt";
		String target = args.length > 1 ? args[1] : "output.txt";

		// try-with-resources closes both files even if something goes wrong
		try (FileInputStream fin = new FileInputStream(source)) {
			System.out.println("Reading " + source + " ...");
			ByteArrayOutputStream content = new ByteArrayOutputStream();
			byte[] buffer = new byte[4096];
			int count;
			while ((count = fin.read(buffer)) != -1) {
				content.write(buffer, 0, count); // reads in blocks, not one byte at a time
			}

			System.out.println("Writing " + target + " ...");
			try (FileOutputStream fout = new FileOutputStream(target)) {
				content.writeTo(fout); // bytes are copied exactly, so any file type works
			}
			System.out.println("Done: copied " + content.size() + " bytes.");
		} catch (FileNotFoundException e) {
			System.out.println("Could not find " + source + ". Check the file name and folder.");
		} catch (IOException e) {
			System.out.println("Something went wrong: " + e.getMessage());
		}
	}
}
