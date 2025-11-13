package se.nackademin.devops24.pingurl;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Collection;

import org.junit.jupiter.api.Test;



import se.nackademin.devops24.pingurl.model.PingedURL;
import se.nackademin.devops24.pingurl.repository.MemoryURLRepository;


public class MemoryURLRepositoryTest {
    @Test()
    void testsave() {
        // give
        MemoryURLRepository repository = new MemoryURLRepository();
        // when and then
        assertThrows(IllegalArgumentException.class, () -> {
            repository.save("example", "http://example.com");
            repository.save("example", "http://example.com");
        });
        assertEquals(1, repository.getUrls().size());

    }
    @Test
    void testgetUrl() {
        // give
        MemoryURLRepository repository = new MemoryURLRepository();
        repository.save("example", "http://example.com");
        // when
        Collection<PingedURL> urls = repository.getUrls();
        PingedURL url = urls.iterator().next();
        // then
        assertEquals("http://example.com", url.getUrl());
    }
    @Test
    void testupdate() {
        // give
        MemoryURLRepository repository = new MemoryURLRepository();
        repository.save("example", "http://example.com");
        Collection<PingedURL> urls = repository.getUrls();
        PingedURL url = urls.iterator().next();
        // when
        repository.update(url);
        // then
        assertEquals(1, repository.getUrls().size());
    }
    @Test
    void testdelete() {
        // give
        MemoryURLRepository repository = new MemoryURLRepository();
        repository.save("example", "http://example.com");
        // when
        repository.delete("example");
        // then
        assertEquals(0, repository.getUrls().size());
    }

}
