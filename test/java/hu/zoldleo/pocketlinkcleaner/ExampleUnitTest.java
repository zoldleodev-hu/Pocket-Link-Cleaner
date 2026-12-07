package hu.zoldleo.pocketlinkcleaner;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {
    @Test
    public void testClean() {
        assertEquals("https://www.tiktok.com/@peterispeter/video/7714476221676948750", PLCleaner.clean("https://vm.tiktok.com/ZN8Q1dRvb/"));
        assertEquals("https://x.com/sticksaucedoods/status/2128593046161736158", PLCleaner.clean("https://x.com/sticksaucedoods/status/2128593046161736158?a=idvBDOx--rYLeioL6tQ&s=33"));
        assertEquals("https://www.youtube.com/shorts/5yTzER4WvJY", PLCleaner.clean("https://youtube.com/shorts/5yTzER4WvJY?si=8B5DAcwzAmAKSNjN"));
        assertEquals("https://www.instagram.com/reel/Demj00Hxr2U/", PLCleaner.clean("https://www.instagram.com/reel/Demj00Hxr2U/?fqnt=NWNnZHhibnpzaXN0"));
        assertEquals("https://www.instagram.com/reel/Dgmtl1BsqGy/", PLCleaner.clean("https://www.instagram.com/reel/Dgmtl1BsqGy/?cnvx=M3ZuYnFzamt6ejd5"));
        assertEquals("https://www.youtube.com/watch?v=oe2fTSL85jA", PLCleaner.clean("https://youtu.be/oe2fTSL85jA?si=nTD40-JSOPma5dQx"));
        assertEquals("https://www.youtube.com/watch?t=7&v=oe2fTSL85jA", PLCleaner.clean("https://youtu.be/oe2fTSL85jA?t=7"));
        assertEquals("https://www.youtube.com/watch?v=oe2fTSL85jA&t=7s", PLCleaner.clean("https://www.youtube.com/watch?v=oe2fTSL85jA&si=nTD40-JSOPma5dQx&t=7s"));
        assertEquals("https://www.youtube.com/watch?t=7s&v=oe2fTSL85jA", PLCleaner.clean("https://www.youtube.com/watch?t=7s&v=oe2fTSL85jA&si=nTD40-JSOPma5dQx"));
    }
}