package steps;

import pages.GooglePage;

import java.util.concurrent.atomic.AtomicReference;

public class GoogleSteps {

    final AtomicReference<GooglePage> _googlePage = new AtomicReference<GooglePage>();
    public GoogleSteps(){
        _googlePage.set(new GooglePage());
    }
    public String getGooglePageTitle() {
        return _googlePage.get().getPageTitle();
    }
}
