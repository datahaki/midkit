// code by jph
package sys;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Path;

public enum DesktopHelper {
  ;
  /** can be used to open folders in explorer (without selecting any specific file in the folder)
   * 
   * @param path */
  public static void open(Path path) {
    try {
      Desktop.getDesktop().open(path.toFile());
    } catch (Exception exception) {
      exception.printStackTrace();
    }
  }

  /** @param string is address in browser
   * @throws URISyntaxException
   * @throws IOException */
  public static void browse(String string) throws IOException, URISyntaxException {
    Desktop.getDesktop().browse(new URI(string));
  }
}
