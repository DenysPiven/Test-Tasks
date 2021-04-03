const assert = require('assert')
const { url } = require('inspector')

describe('webdriver.io page', () => {
    xit('should like all photos on instapage', () => {
        let yourLogin = 'YOUR_LOGIN';
        let yourPassword = 'YOUR_PASSWORD';
        
        let targetPage = 'yulia.nik_';
        let countPhoto = 100;

        browser.url('https://www.instagram.com/');
        let login = $('[name="username"]');
        let password = $('[name="password"]');

        login.setValue(yourLogin);
        password.setValue(yourPassword);

        let enterButton = $('[type="submit"]');
        enterButton.click(); 

        browser.pause(3000);

        browser.url('https://www.instagram.com/' + targetPage);

        browser.pause(900);

        let currentPhoto = $('//article//img/../../../..');
        currentPhoto.click();
        for (let i = 0; i < countPhoto; i++) {
        let like = $('svg[aria-label$="равится"]');
        console.log(like.getAttribute('aria-label'));
        if(like.getAttribute('aria-label')=="Нравится"){
            like.click();
        }
        let rightArrow = $('=Далее');
        rightArrow.click();
        browser.pause(900);
        }
    });
});