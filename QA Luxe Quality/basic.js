const assert = require('assert')
const { url } = require('inspector')
const mainPage = require('../page/main.page.js')

describe('webdriver.io page', () => {
    // Lesson 2-3
    xit('should have the right title', () => {
        browser.url('https://v5.webdriver.io')
        const title = browser.getTitle()
        assert.strictEqual(title, 'WebdriverIO · Next-gen browser and mobile automation test framework for Node.js | WebdriverIO')
    })

    // Lesson 4
    xit('should demonstrate the addValue command', () => {
        browser.url('https://v5.webdriver.io')
        let input = $('#search_input_react')
        input.addValue('test')
        browser.pause(4000);
        input.addValue(123)
        browser.pause(2000);
    
        let value = input.getValue()
        assert(value === 'test123') // true
    })

    // Lesson 5
    xit('should demonstrate setValue command', function () {
        browser.url('https://v5.webdriver.io');
        const elem = $('#search_input_react');
        elem.setValue('test123');
        browser.pause(2000);
    })

    xit('should demonstrate the click command', () => {
        browser.url('https://webdriver.io');
        const blogButton = $('[href="/blog"]')
        browser.pause(2000);
        blogButton.click()
        browser.pause(2000);
        const guideButton = $('[href="/docs/gettingstarted"]')
        guideButton.click()
        browser.pause(2000);
    })

    // Lesson 7 
    xit('should demonstrate the getAttribute command', () => {
        browser.url('https://v5.webdriver.io');
        const input = $('#search_input_react');
        let attr = input.getAttribute('title')
        console.log("Title attribute is: " + attr) // outputs: "Search"

        input.setValue('test123');
        attr = input.getAttribute('value')
        console.log("Value attribute is: " + attr) // outputs: test123
    })

    // Lesson 8
    xit('should demonstrate the getLocation function', () => {
        browser.url('https://v5.webdriver.io');
        const logo = $('#search_input_react')
        const location = logo.getLocation();
        console.log(location); 
    
        const xLocation = logo.getLocation('x')
        console.log("xLocation" + xLocation);
 
    });

    xit('should demonstrate the getText function', () => {
        browser.url('https://v5.webdriver.io');
        const blogButton = $('[href="/blog/"]')
        console.log("Text for element:" + blogButton.getText());
    });

    // Lesson 9 HOMEWORK 1
    xit('should demonstrate the homework1', () => {
        browser.url('https://webdriver.io');
        
        const apiButton = $('[href="/docs/api"]');
        apiButton.click();

        console.log(apiButton.getAttribute('href'));
        
        const introdaction = $('[class="docTitle_Oumm"]');
        console.log(introdaction.getText());
        
        const JSONWireprotocol = $('//*[text()="JSONWire protocol"]');
        console.log(JSONWireprotocol.getAttribute('href'));

        const search = $('[class="DocSearch-Button-Container"]');
        search.click();
        const input = $('[class="DocSearch-Input"]');
        input.setValue('test is ');
        input.addValue('DONE!');
        browser.pause(5000);
    });

    // Lesson 10
    xit('should detect if an element is clickable', () => {
        browser.url('https://v5.webdriver.io');
        const blogButton = $('[href="/blog/"]');
        let clickable = blogButton.isClickable();
        console.log("IS CLICABLE?: " + clickable); // outputs: true or false 
    })

    xit('should detect if an element is displayed', () => {
        browser.url('https://v5.webdriver.io');
        const blogButton = $('[href="/blog/"]');
        let isDisplayed = blogButton.isDisplayed();
        console.log("IS DISPLAYED?: " + isDisplayed); // outputs: true or false 
    })

    xit('should detect if an element is displayed in viewport', () => {
        browser.url('https://v5.webdriver.io');
        let isBlogDisplayedInViewport = $('[href="/blog/"]').isDisplayedInViewport();
        console.log("isBlogDisplayedInViewport: " + isBlogDisplayedInViewport); //outputs: true

        let isGitHubDisplayedInViewport = $('#footer [href="https://github.com/webdriverio/webdriverio"]').isDisplayedInViewport();
        console.log("isGitHubDisplayedInViewport: " + isGitHubDisplayedInViewport); //outputs: true
    })

    // Lesson 11
    xit('should detect if an element is enable', () => {
        browser.url('https://v5.webdriver.io');
        const blogButton = $('[href="/blog/"]');
        let isEnabled = blogButton.isEnabled();
        console.log("isEnabled: " + isEnabled); // outputs: true
    })

    xit('should detect the focus of an element', () => {
        browser.url('https://v5.webdriver.io');
        const input = $('#search_input_react')
        console.log("search isFocused() before click:" + input.isFocused()); // outputs: false
        browser.pause(2000);
        input.click();
        console.log("search isFocused() after click:" + input.isFocused()); // outputs: true
        browser.pause(2000);
    });

    xit('should move to element', () => {
        browser.url('https://v5.webdriver.io');
        let GitHubLink = $('#footer [href="https://github.com/webdriverio/webdriverio"]');
        browser.pause(4000);
        GitHubLink.scrollIntoView();
        browser.pause(3000);
        const blogButton = $('[href="/blog/"]');
        blogButton.scrollIntoView();
        browser.pause(3000);
    });

    // Lesson 12
    xit('should a screenshot of browser view', () => {
        browser.url('https://v5.webdriver.io');
        const elem = $('#footer [href="https://github.com/webdriverio/webdriverio"]');
        elem.saveScreenshot('elemScreenshot.png');
    });

    xit('should switch to another window', () => {
        //open url
        browser.url('https://google.com');
        //create new window
        browser.newWindow('https://v5.webdriver.io')
        browser.pause();

        //switch back via url match
        browser.switchWindow('google.com');
        browser.pause(2000);
        //switch back via title match
        browser.switchWindow('Next-gen WebDriver test framework');
        browser.pause(2000); 
    });

    // Lesson 13
    xit('should wait until', () => {
        browser.url('https://v5.webdriver.io');
        browser.waitUntil(() => {
            return $('[href="/blog/"]').isDisplayed();
        }, 5000, "blog is not displayed");
    });

    xit('should get html for certain elements', () => {
        browser.newWindow('https://webdriver.io/docs/api');
        var outerHtml = $('.navbar__link--active').getHTML();
        console.log('outerHtml:' + outerHtml);

        var innerHtml = $('.navbar__link--active').getHTML(false);
        console.log('innerHtml:' + innerHtml);
    })

    // Lesson 14 HOMWORK 2
    xit('should demonstrate the homework2', () => {
        browser.url('https://v5.webdriver.io/docs/api.html');
        let JSONWireProtocol = $('//*[text()="JSONWire protocol"]');
        browser.pause(1000);

        browser.newWindow(JSONWireProtocol.getAttribute('href'));
        browser.switchWindow('github.com');
        let wikiIsDisplayed = $('strong a[href="/SeleniumHQ/selenium/wiki"]').isDisplayed();
        console.log("Wiki element isDisplayed?: " + wikiIsDisplayed); //true
        browser.pause(1000);

        browser.switchWindow('v5.webdriver.io');
        browser.waitUntil(() => {
            return $('.postHeaderTitle').getText() == "API Docs";
        }, 5000, "text is not equal");
        $('.postHeaderTitle').saveScreenshot("postHeaderTitle.png");
        
        let twitter = $('[href="https://twitter.com/webdriverio"]');
        console.log("twitter is displayed?: " + twitter.isDisplayed()); //true
        console.log("twitter is displayed in view port?: " + twitter.isDisplayedInViewport()); //false
        twitter.scrollIntoView();
        browser.pause(1000);

        console.log("twitter is displayed?: " + twitter.isDisplayed()); //true
        console.log("twitter is displayed in view port?: " + twitter.isDisplayedInViewport()); //true
        
        const helpButton = $('[href="/help.html"]');
        console.log("helpButton is focused?: " + helpButton.isFocused()); //false
        helpButton.click();
        console.log("helpButton after click is focused?: " + helpButton.isFocused()); //false
    });

    // Lesson 17 HOMEWORK 3
    /*
    //h3[contains(text(),'Introduction')]
    //a[contains(text(),'API Docs')]
    //h3[contains(text(),'Protocols')]
    //a[contains(text(),'Webdriver Protocol')]
    //a[contains(text(),'Appium')]
    //a[text()='JSON Wire Protocol']
    //a[text()='Mobile JSON Wire Protocol']
    //a[text()='Chromium']
    //a[text()='Sauce Labs']
    //*[text()='Selenium Standalone']
    [href*='appium.io']
    a[href*='webdriver.io']
    li a[href='#contribute']
    //p[2]

    //*[text()='Docs']
    //*[contains(text(),'Getting')]
    //*[contains(text(),'Reference')]
    //div/a[text()='Help']
    //*[text()='Community']
    //*[contains(text(),'Stack O')]
    //a[contains(text(),'Support')]
    //a[contains(text(),'Twitter')]
    //*[text()='More']
    [href='/blog']
    //div/a[text()='GitHub']
    */
  
    // Lesson 18
    // xit('should do test', () => {
    //   })
    // it.skip('should skip test', () => {
    // })
    // it.only('should only test', () => {
    // })

    // Lesson 21 HOMEWORK 4
    /*
    Test case 1:
    Title: SingUp in GitHub with already used Username
    1. Go to https://github.com/
    2. Clear "Email" input
    3. Type incorrect email //pivden2000
    4. Click button "Sing up for GitHub"
    Expected result: "Адрес електронной почты должен содержать символ @ ..." message was displayed.
    Uset stays onthe same page.
    */

    xit('SingUp in GitHub with already used Username', () => {
        browser.url("https://github.com/");
        let input = $("#user_email");
        input.setValue("pivden2000");
        let button = $("//button[contains(text(),'up')]");
        button.click();
        browser.pause();
    })

    /*
    Test case 2:
    Title: Find user by NickName
    1. Go to https://github.com/
    2. Clear "Search" input
    3. Enter NickName //PivDen2000
    4. Click "Users" menu-item 
    Expected result: List with user NickName was displayed.
    */

    xit('Find user by NickName', () => {
        browser.url("https://github.com/");
        let input = $('[placeholder="Search GitHub"]');
        input.setValue("PivDen2000\n");
        let button = $("//a[contains(text(),'Users')]");
        button.click();
        browser.pause();
    })
    
    /*
    Test case 3:
    Title: Find Blog and returns back
    1. Go to https://github.com/
    2. Scroll down to footer.
    3. Click "Blog"
    4. Click "Back to GitHub.com"
    Expected result: Main page.
    */

    xit('SingUp in GitHub with already used Username', () => {
        browser.url("https://github.com/");
        let button = $("//*[contains(text(),'Blog')]");
        button.scrollIntoView();
        browser.pause();
        button.click();
        browser.pause();
        $('//*[contains(text(),"Back")]').click();
        browser.pause();
    })

    /*
    Test case 4:
    Title: SingIn in GitHub with incorrect data.
    1. Go to https://github.com/
    2. Click "Sing in" button
    3. Click "Sing in" button
    Expected result: "Incorrect username or password." message was displayed
    */

    xit('SingUp in GitHub with already used Username', () => {
        browser.url("https://github.com/");
        $('[href="/login"]').click();
        $('[value="Sign in"]').click();
        browser.pause();
    })

    /*
    Test case 5:
    Title: Open GitHub mobile
    1. Go to https://github.com/
    2. Click "Why GitHub?" button
    3. Click "Mobile" button
    4. Click "Play Market" button
    Expected result: GitHub mobile page in PlayMarket was opened.
    */

    xit('SingUp in GitHub with already used Username', () => {
        browser.url("https://github.com/");
        $('//*[contains(text(),"Why")]').click();
        $('//*[contains(text(),"Why")]').click();
        $('[href="/mobile"]').click();
        $('[href="https://play.google.com/store/apps/details?id=com.github.android"]').click();
        browser.pause();
    })

    // Lesson 27
    xit('should demonstrate the addValue command', () => {
        browser.url('https://v6.webdriver.io')
        mainPage.searchInput.addValue('test')
        browser.pause(2000);
        mainPage.setUserName("type with method");
        browser.pause(2000);
    })

})