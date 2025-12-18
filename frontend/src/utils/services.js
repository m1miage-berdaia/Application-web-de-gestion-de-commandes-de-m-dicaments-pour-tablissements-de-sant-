
export const postRequest = async (url, body) => {
  try {
    const response = await fetch(url, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(body),
    });

    const data = await response.json();

    if (!response.ok) {
      return { error: true, message: data };
    }

    return data;
  } catch (err) {
    return {
      error: true,
      message: { detail: "Network error. Please try again later." },
    };
  }
};

export const getRequest = async (url) => {
  try {
    const response = await fetch(url);

    const data = await response.json();

    if (!response.ok) {
      return { error: true, message: data };
    }

    return data;
  } catch (err) {
    return {
      error: true,
      message: { detail: "Network error. Please try again later." },
    };
  }
};

export const deleteRequest = async (url) => {
  const response = await fetch(url, {
    method: "DELETE",
  });
  const data = await response.text();
  if (!response.ok) {
    let message = "An error occured ...";

    if (data?.error) {
      message = data.message;
    }
    return { error: true, message };
  }

  return data;
};

export const putRequest = async (url, body) => {
  const response = await fetch(url, {
    method: "PUT",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(body),
  });

  const data = await response.json();
  if (!response.ok) {
    let message;

    if (data?.error) {
      message = data.message;
    } else {
      message = data;
    }
    return { error: true, message };
  }

  return data;
};
