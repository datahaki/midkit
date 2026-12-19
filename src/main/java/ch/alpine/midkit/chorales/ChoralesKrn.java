// code by jph
package ch.alpine.midkit.chorales;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import ch.alpine.extern.HomeDirectory;
import ch.alpine.extern.PathName;
import ch.alpine.sonata.Joints;
import ch.alpine.tensor.Tensor;
import ch.alpine.tensor.alg.Dimensions;
import ch.alpine.tensor.io.Export;

enum ChoralesKrn {
  ;
  static void main() throws IOException {
    Path path = HomeDirectory.Database.resolve("bach-370-chorales", "kern");
    Path dest = HomeDirectory.Database.resolve("Sequences", "ChromaLH");
    Files.createDirectories(dest);
    int count = 0;
    for (Path file : Files.list(path).sorted().toList()) {
      try {
        PathName pathName = PathName.of(file);
        Tensor sequence = ScoreEncoder.file(file, Joints::chromaLH);
        Export.of(dest.resolve(pathName.title() + ".csv"), sequence);
        IO.println(count + " " + Dimensions.of(sequence));
      } catch (Exception exception) {
        System.err.println(file);
        exception.printStackTrace();
      }
      ++count;
    }
  }
}
