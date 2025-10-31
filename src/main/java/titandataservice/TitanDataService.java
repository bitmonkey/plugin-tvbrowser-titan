package titandataservice;

import java.io.File;
import java.util.logging.Logger;
import java.util.Properties;

import devplugin.AbstractTvDataService;
import devplugin.Channel;
import devplugin.ChannelGroup;
import devplugin.ChannelGroupImpl;
import devplugin.Date;
import devplugin.PluginInfo;
import devplugin.Program;
import devplugin.ProgramFieldType;
import devplugin.ProgressMonitor;
import devplugin.Version;
import tvdataservice.SettingsPanel;
import tvdataservice.TvDataUpdateManager;
import util.exc.TvBrowserException;
import util.ui.Localizer;


public class TitanDataService extends devplugin.AbstractTvDataService {

    private static final Localizer mLocalizer = Localizer.getLocalizerFor(TitanDataService.class);
    private static final Logger mLog = Logger.getLogger(TitanDataService.class.getName());
    private static final Version VERSION = new Version(0,0,1);

    public PluginInfo getInfo() {
        return new PluginInfo(
            TitanDataService.class,
            "Titan Data",
            "Loads data for channels on Titan."
        );
    }

    public boolean supportsDynamicChannelGroups() {
        return false;
    }

    public boolean supportsDynamicChannelList() {
        return false;
    }

    public boolean hasSettingsPanel() {
        return false;
    }

    public ChannelGroup[] checkForAvailableChannelGroups(ProgressMonitor monitor) {
        throw new UnsupportedOperationException("Not Implemented");
    }

    public Channel[] checkForAvailableChannels(ChannelGroup group, ProgressMonitor monitor) {
        throw new UnsupportedOperationException("Not Implemented");
    }

    public SettingsPanel getSettingsPanel() {
        throw new UnsupportedOperationException("NotImplemented");
    }

    public ChannelGroup[] getAvailableGroups() {
        return new ChannelGroup[]{
            new ChannelGroupImpl("tvguidecouk", "tvguide.co.uk", "tvguide.co.uk listings",
                "tvguide.co.uk")};
    }

    public Channel[] getAvailableChannels(ChannelGroup group) {
        /* TODO: implement code to generate channel lit */

        return new Channel[2];
    }

    public Properties storeSettings() {
        return new Properties();
    }

    public void loadSettings(Properties settings) {
        //TODO
    }

    public void updateTvData(TvDataUpdateManager updateManager, Channel[] channelArr, 
            Date startDate, int dateCount, ProgressMonitor monitor) {
                //TODO: implement me 
    }

    public void setWorkingDirectory(File dataDir) {
        //TODO
    }
}