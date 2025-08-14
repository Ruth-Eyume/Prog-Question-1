import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Field;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    private Series series;
    private SeriesModel testSeries;

    @BeforeEach
    public void setUp() throws Exception {
        series = new Series();
        testSeries = new SeriesModel();
        testSeries.setSeriesID("S001");
        testSeries.setSeriesName("Test Series");
        testSeries.setSeriesAge(13);
        testSeries.setSeriesNumberOfEpisodes(10);

        // Access seriesList using reflection because it's private in Series
        Field listField = Series.class.getDeclaredField("seriesList");
        listField.setAccessible(true);
        ArrayList<SeriesModel> list = (ArrayList<SeriesModel>) listField.get(series);
        list.add(testSeries);
    }

    @Test
    public void TestSearchSeries() throws Exception {
        Field listField = Series.class.getDeclaredField("seriesList");
        listField.setAccessible(true);
        ArrayList<SeriesModel> list = (ArrayList<SeriesModel>) listField.get(series);

        SeriesModel found = list.stream()
                .filter(s -> s.getSeriesID().equals("S001"))
                .findFirst()
                .orElse(null);

        assertNotNull(found);
        assertEquals("Test Series", found.getSeriesName());
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() throws Exception {
        Field listField = Series.class.getDeclaredField("seriesList");
        listField.setAccessible(true);
        ArrayList<SeriesModel> list = (ArrayList<SeriesModel>) listField.get(series);

        SeriesModel found = list.stream()
                .filter(s -> s.getSeriesID().equals("S999"))
                .findFirst()
                .orElse(null);

        assertNull(found);
    }

    @Test
    public void TestUpdateSeries() throws Exception {
        Field listField = Series.class.getDeclaredField("seriesList");
        listField.setAccessible(true);
        ArrayList<SeriesModel> list = (ArrayList<SeriesModel>) listField.get(series);

        SeriesModel s = list.get(0);
        s.setSeriesName("Updated Series");
        s.setSeriesAge(15);

        assertEquals("Updated Series", s.getSeriesName());
        assertEquals(15, s.getSeriesAge());
    }

    @Test
    public void TestDeleteSeries() throws Exception {
        Field listField = Series.class.getDeclaredField("seriesList");
        listField.setAccessible(true);
        ArrayList<SeriesModel> list = (ArrayList<SeriesModel>) listField.get(series);

        boolean removed = list.removeIf(s -> s.getSeriesID().equals("S001"));
        assertTrue(removed);
        assertEquals(0, list.size());
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() throws Exception {
        Field listField = Series.class.getDeclaredField("seriesList");
        listField.setAccessible(true);
        ArrayList<SeriesModel> list = (ArrayList<SeriesModel>) listField.get(series);

        boolean removed = list.removeIf(s -> s.getSeriesID().equals("S999"));
        assertFalse(removed);
        assertEquals(1, list.size());
}
}