package titandataservice;

import java.io.IOException;
import java.io.File;
import java.lang.InterruptedException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.ArrayList;
import java.util.Properties;
import java.util.logging.Logger;

import javax.management.RuntimeErrorException;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;

import devplugin.Channel;
import devplugin.ChannelGroup;
import devplugin.ChannelGroupImpl;
import devplugin.Date;
import devplugin.PluginInfo;
import devplugin.ProgressMonitor;
import devplugin.Version;
import tvdataservice.SettingsPanel;
import tvdataservice.TvDataUpdateManager;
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
        HttpResponse<String> response = this.fetchChannelsJSON();

        if (response == null) {
            return new Channel[] {};
        } else if(response.statusCode() != 200) {
            mLog.warning("Channel fetch got non HTTP 200 response of " + response.statusCode());
            return new Channel[] {};
        }

        Channel[] channels = this.parseChannels(response.body());
        return channels;
    }

    private HttpResponse<String> fetchChannelsJSON() {
        HttpResponse<String> response = null; 
        HttpClient webClient =  HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.ALWAYS)
            .build();

        try {
            URI listingURI = new URI(
                "https://api-2.tvguide.co.uk/listings?platform=virgin&region=wales&view=grid&date=2025-10-31&hour=17&details=false"
            );

            HttpRequest request = HttpRequest.newBuilder()
            .uri(listingURI)
            .header(
                "UserAgent", 
                "Mozilla/5.0 (X11; Linux x86_64; rv:144.0) Gecko/20100101 Firefox/144.0")
                .build();

            response = webClient.send(request, BodyHandlers.ofString());
        }
        catch(URISyntaxException e) {
            mLog.severe("Invalid channel URI");
        }
        catch(IOException e) {
            mLog.severe("Error retreiving Channel data");
        }
        catch (InterruptedException e) {
        }

        return response;
    }

    private Channel[] parseChannels(String json) {
        JsonFactory jfactory = new JsonFactory();
        ArrayList<Channel> channelList = new ArrayList<Channel>();

        try {
            JsonParser jparser = jfactory.createParser(json);
            JsonToken token = jparser.nextToken();
            if (token == null) {
                return channelList.toArray(new Channel[0]);
            }
            if (token != JsonToken.START_ARRAY) {
                throw new RuntimeException("Expected START_ARRAY at root but found " + token);
            }
            while(jparser.nextToken() != JsonToken.END_ARRAY) {
                //TODO: Parse channel object. Use custom deserialiser?
            }
        } catch(IOException e) {
            mLog.severe("IO Exception when parsing channel JSON:" + e.getMessage());
        }
        return channelList.toArray(new Channel[0]);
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