package titandataservice;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import devplugin.ChannelGroup;

import titandataservice.TitanDataService;

public class DataFetchTest {

    private TitanDataService titanPlugin;

    @Before
    public void setUp() {
        this.titanPlugin = new TitanDataService();
    }
    
    @Test
    public void testChannelFetchBadHTTPResponse() {
        ChannelGroup[] channelGroups = this.titanPlugin.getAvailableGroups();
        this.titanPlugin.getAvailableChannels(channelGroups[0]);
        assertTrue("Implement test that mocks httpresponse to test logic", false);;
    }
}
