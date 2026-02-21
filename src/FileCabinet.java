import java.util.*;
import java.util.stream.Stream;

public class FileCabinet implements Cabinet {
    private final List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return getAllFolders(folders).filter(f -> f.getName().equals(name)).findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return getAllFolders(folders).filter(f -> f.getSize().equals(size)).toList();
    }

    @Override
    public int count() {
        return (int) getAllFolders(folders).count();
    }

   private Stream<Folder> getAllFolders(List<Folder> folders) {
        return folders.stream()
                .flatMap(f -> {
                    if (f instanceof MultiFolder multiFolder) {
                        return Stream.concat(Stream.of(f), getAllFolders(multiFolder.getFolders()));
                    }
                    return Stream.of(f);
                });
   }
}

