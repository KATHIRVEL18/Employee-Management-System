import React, { useEffect } from "react";
import { useState } from "react";
import {
  createEmployee,
  getEmployee,
  updateEmployee,
} from "../Service/EmployeeService";
import { useNavigate, useParams } from "react-router-dom";

const Employee = () => {
  const [employee, setEmployee] = useState({});
  const navigator = useNavigate();
  const [errors, setErrors] = useState({
    firstName: "",
    lastName: "",
    email: "",
  });
  const { id } = useParams();

  useEffect(() => {
    if (id) {
      getEmployee(id)
        .then((response) => {
          setEmployee(response.data);
          console.log(response.data);
        })
        .catch((errors) => console.log("Error in fecting response", errors));
    }
  }, [id]);

  function handleInput(e) {
    const name = e.target.name;
    const value = e.target.value;
    setEmployee((oldEmp) => ({ ...oldEmp, [name]: value }));
  }

  function saveOrUpdateEmployee(e) {
    e.preventDefault();
    if (validateForm()) {
      console.log(employee);

      if (id) {
        updateEmployee(id, employee)
          .then((response) => {
            console.log(response.data);
            navigator("/employees");
          })
          .catch((error) => console.log(errors));
      } else {
        createEmployee(employee);
        navigator("/employees");
      }
    }
  }

  function validateForm() {
    let valid = true;
    const errorCopy = { ...errors };

    if (employee.firstName.trim()) {
      errorCopy.firstName = "";
    } else {
      errorCopy.firstName = "First Name is required.";
      valid = false;
    }
    if (employee.lastName.trim()) {
      errorCopy.lastName = "";
    } else {
      errorCopy.lastName = "Last Name is required.";
      valid = false;
    }
    if (employee.email.trim()) {
      errorCopy.email = "";
    } else {
      errorCopy.email = "Email is required.";
      valid = false;
    }

    setErrors(errorCopy);
    return valid;
  }

  //   function pageTitle() {
  //     if (id) return <h2 className="text-center">Update Employee</h2>;
  //     else return <h2 className="text-center">Add Employee</h2>;
  //   }

  let title = id ? "Update" : "Add";

  return (
    <>
      <div className="container ">
        <br />
        <br />
        <div className="row">
          <div className="card col-md-6 offset-md-3 offset-md-3">
            <h2 className="text-center">{title} Employee</h2>
            <div className="card-body">
              <form action="">
                <div className="form-group mb-3">
                  <input
                    type="text"
                    placeholder="Enter First Name"
                    name="firstName"
                    value={employee.firstName}
                    className={`form-control ${
                      errors.firstName ? "is-invalid" : ""
                    }`}
                    onChange={handleInput}
                  />
                  {errors.firstName && (
                    <div className="invalid-feedback">{errors.firstName}</div>
                  )}
                </div>
                <div className="form-group mb-3">
                  <input
                    type="text"
                    placeholder="Enter Last Name"
                    name="lastName"
                    value={employee.lastName}
                    className={`form-control ${
                      errors.lastName ? "is-invalid" : ""
                    }`}
                    onChange={handleInput}
                  />
                  {errors.lastName && (
                    <div className="invalid-feedback">{errors.lastName}</div>
                  )}
                </div>
                <div className="form-group mb-3">
                  <input
                    type="text"
                    placeholder="Enter Email"
                    name="email"
                    value={employee.email}
                    className={`form-control ${
                      errors.email ? "is-invalid" : ""
                    }`}
                    onChange={handleInput}
                  />
                  {errors.email && (
                    <div className="invalid-feedback">{errors.email}</div>
                  )}
                </div>
                <button
                  className="btn btn-success w-100"
                  onClick={saveOrUpdateEmployee}
                >
                  {title.toUpperCase()}
                </button>
              </form>
            </div>
          </div>
        </div>
      </div>
    </>
  );
};

export default Employee;
