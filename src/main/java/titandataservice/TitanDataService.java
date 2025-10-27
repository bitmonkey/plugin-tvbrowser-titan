import java.util.logging.Logger;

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
import util.exc.TvBrowserException;
import util.ui.Localizer;


public class TitanDataService extends devplugin.AbstractTvDataService {

    private static final Localizer mLocalizer = Localizer.getLocalizerFor(TitanDataService.class);
    private static final Logger mLog = Logger.getLogger(TitanDataService.class.getName());
    private static final Version VERSION = new Version(0,0,1);
    private ChannelGroup mChannelGroup = new ChannelGroupImpl("Titan", "Titan", "Titan", "Titan");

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
        throw new Exception("Not Implemented");
    }

    public Channel[] checkForAvailableChannels(ChannelGroup group, ProgressMonitor monitor) {
        throw new Exception("Not Implemented");
    }

    public SettingsPanel getSettingsPanel() {
        throw new Exception("NotImplemented");
    }  

    public ChannelGroup[] getAvailableGroups() {
        return new ChannelGroup[]{mChannelGroup};
    }

    public Channel[] getAvailableChannels(ChannelGroup group) {
        /* TODO: implement code to generate channel lit */

    }
}