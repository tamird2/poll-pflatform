import {loggedOut, useAuthContext} from "../context/AuthContextProvider.jsx";
import {NavLink} from "react-router";
import * as PollProjectApi from "../api/PollProjectApi.js";

export default function PollNav() {
    const { auth, setAuth } = useAuthContext();

    async function deleteAccount() {
        await PollProjectApi.deleteUser(auth.name);
        setAuth(loggedOut);
    }

    return <nav className="navbar navbar-dark pt-2 pb-2">
    <span className="navbar-brand">
        <strong>Poll App</strong>
    </span>
        <div className="navbar-nav ms-auto text-end d-flex flex-row gap-2">
            {auth.loggedIn && <NavLink className="nav-link" to="/polls">Pending Polls   </NavLink>}
            {auth.loggedIn && <NavLink className="nav-link" to="/polls/created">Created Polls   </NavLink>}
            {auth.loggedIn && <button className="btn btn-link nav-link" onClick={deleteAccount}>Delete Account</button>}
            <NavLink className="nav-link" to="/login">{auth.loggedIn ? "Log out" : "Log in"}</NavLink>
        </div>
    </nav>;
}