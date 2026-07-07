import {useRef, useState} from "react";
import {loggedOut, useAuthContext} from "../context/AuthContextProvider.jsx";
import * as PollProjectApi from "../api/PollProjectApi.js";
import {useNavigate} from "react-router";


export default function LoginPage() {
    const { auth, setAuth } = useAuthContext();
    const [createAccount, setCreateAccount] = useState(false);
    const name = useRef(undefined);
    const password = useRef(undefined);
    const navigate = useNavigate();
    function logOut() {
        setAuth(loggedOut);
    }

    async function logIn() {
        const newAuth = {name: name.current.value, password: password.current.value};
        await PollProjectApi.logIn(newAuth);
        newAuth.loggedIn = true;
        setAuth(newAuth);
        navigate("/polls");
    }

    async function register() {
        const newAuth = {name: name.current.value, password: password.current.value};
        await PollProjectApi.registerUser({userName: newAuth.name, password: newAuth.password});
        newAuth.loggedIn = true;
        setAuth(newAuth);
        navigate("/polls");
    }

    if (auth.loggedIn) {
        return <>
            <p><em>Currently logged in as: <strong>{auth.name}</strong></em></p>
            <button className="btn btn-outline-danger col-12" onClick={logOut}>Log out</button>
        </>;
    } else {
        return <>
            <p><em>Currently not logged in.</em></p>
            <div className="form-check mb-sm-3">
                <input id="new-account" className="form-check-input" type="checkbox"
                       onChange={e => setCreateAccount(e.target.checked)}/>
                <label className="form-check-label" htmlFor="new-account">I want to create a new account.</label>
            </div>
            <div className="row mb-sm-3">
                <label className="col-sm-3 col-form-label text-end" htmlFor="name">User name:</label>
                <div className="col-sm-9">
                    <input id="name" className="form-control" placeholder="Your name" ref={name}/>
                </div>
            </div>
            <div className="row mb-sm-3">
                <label className="col-sm-3 col-form-label text-end" htmlFor="password">Password:</label>
                <div className="col-sm-9">
                    <input type="password" id="password" className="form-control" placeholder="***" ref={password}/>
                </div>
            </div>
            {createAccount
                ? <button className="btn btn-primary col-12" onClick={register}>Register</button>
                : <button className="btn btn-primary col-12" onClick={logIn}>Log in</button>
            }
        </>;
    }
}