                                                            const total = bill + tipAmount;

                                                                                                        // Calculate amount per person
                                                                                                            const perPerson = total / people;

                                                                                                                // Display result                                                                                                                    result.textContent = "Each person pays: ₹" + perPerson.toFixed(2);
}
