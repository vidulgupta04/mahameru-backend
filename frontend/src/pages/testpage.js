import React from 'react';
//import {apicall} from '../service/testapi';
import axios from 'axios';
import { Component } from 'react';

export default class testpage extends Component {
    constructor(props) {
        super(props)
        this.refreshCourses = this.refreshCourses.bind(this)
    }

    componentDidMount() {
        this.refreshCourses();
    }
    
    refreshCourses(){
        axios.get(`http://localhost:8080/`).then(
            Response => {
                console.log(Response);
            }
        )
    }

    loginuser = () => {
        var obj = new Object;
        obj.username = "vidulgupta@gmail.com";
        obj.password = "107342818555548305443";
        let data = JSON.stringify(obj);

        axios.post('http://localhost:8080/login', data, {
            headers: {
                'Content-Type': 'application/json',
            }
        }).then(
            Response => {
                console.log(Response);
            }
        )
    }
    render(){
        return(
            <div id="blackDrop" style={{position: "absolute",top:"0px",background: "#00000090",height: "100%",width: "100%", zIndex: "91"}}>
                <div style={{width: "100%",float: "right"}} ><i className="fa fa-times" style={{fontSize: "40px", color: "white", float: "right"}}></i></div>
                <div className="row" style={{position: "relative",top: "20px",margin: "auto", background: "white", borderRadius: "5px",width:"80%"}}>
                    <div className="col-xl-6 col-lg-6 col-md-6 col-sm-12 col-xs-12" style={{textAlign: "center",height: "350px",overflow: "auto"}}>
                        <div id="loginForm" style={{marginBottom: "0px"}}>
                            <h2 style={{color:"black"}}> Login Credentials</h2>
			                <div style={{color:"black",textAlign: "left"}}><label>Username</label></div>
			                <input id="userNameLoginEle" type="text" className="form-control" placeholder="Username"/>
			                <div style={{color:"black",textAlign: "left"}}><label>Password</label></div>
			                <input id="passWordLoginEle" type="password" className="form-control" placeholder="password"/>
                            <div style={{display: "inline-flex"}}>
			                    <button className="btn btn-success" style={{margin: "20px"}} onClick={this.loginuser}>Login</button>
                			</div>
	
                </div>
	
                </div>
	                    
                </div>
            </div>

        );
    }
}
