import {useSchoolIdContext} from "../context/SchoolIdContextProvider.jsx";
import {useAuthContext} from "../context/AuthContextProvider.jsx";
import {NavLink} from "react-router";
import * as DateUtil from "../util/DateUtil.js";

export default function MensaNav() {
    const { auth } = useAuthContext();
    const { schoolId } = useSchoolIdContext();

    return <nav className="navbar navbar-dark navbar-expand-sm pt-2 pb-2">
        <span className="navbar-brand">
            <strong>Mensa App</strong>
        </span>
        <button data-bs-toggle="collapse" data-bs-target="#mainnav" type="button" className="navbar-toggler collapsed">
            <span className="navbar-toggler-icon"></span>
        </button>
        <div id="mainnav" className="navbar-collapse collapse">
            <div className="navbar-nav ms-auto text-end">
                <NavLink className="nav-link" to="/schools">Schools</NavLink>
                {schoolId !== undefined && auth.roles.includes("USER") &&
                    <NavLink className="nav-link" to={"/menu/" + DateUtil.today()}>Menu</NavLink>}
                {schoolId !== undefined && auth.roles.includes("USER") &&
                    <NavLink className="nav-link" to="/dishes">Dishes</NavLink>}
                {auth.roles.includes("ADMIN") &&
                    <NavLink className="nav-link" to="/users">Users</NavLink>}
                <NavLink className="nav-link" to="/login">{auth.loggedIn ? "Log out" : "Log in"}</NavLink>
            </div>
        </div>
    </nav>;
}