import { Component } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-test',
  styleUrl: './test.css',
  templateUrl: './test.html',
})
export class Test {
  name = 'Guest';
  message = '';
  msg = '';

  onClickHandler(event: any) {
    //console.log('Button clicked');
    console.log(event.target.id);
  }

  onLoginHandler() {
    this.name = 'John';
  }

  onSendHandler(mytext: any) {
    this.message = mytext.value;
  }

  onKeyPressHandler(myinput: any) {
    this.msg = myinput.value;
  }
}
