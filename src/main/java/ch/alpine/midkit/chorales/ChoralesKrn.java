// code by jph
package ch.alpine.midkit.chorales;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import ch.alpine.extern.HomeDirectory;
import ch.alpine.extern.PathName;
import ch.alpine.tensor.Tensor;
import ch.alpine.tensor.alg.Dimensions;
import ch.alpine.tensor.io.Export;

enum ChoralesKrn {
  ;
  static void main() throws IOException {
    Path path = HomeDirectory.Database.resolve("bach-370-chorales", "kern");
    Path dest = HomeDirectory.Database.resolve("Sequences", "chroma");
    Files.createDirectories(dest);
    for (Path file : Files.list(path).toList())
      try {
        PathName pathName = PathName.of(file);
        Tensor sequence = ScoreEncoder.chroma(file);
        Export.of(dest.resolve(pathName.title() + ".csv"), sequence);
        IO.println(Dimensions.of(sequence));
      } catch (Exception exception) {
        exception.printStackTrace();
      }
  }
}
